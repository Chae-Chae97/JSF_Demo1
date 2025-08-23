package com.example.demo1.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.demo1.domain.User;
import com.example.demo1.repository.UserRepository;

//Serviceが付いたクラスをスキャンしてSpringビーンとして登録し、他のコンポーネントで
//このビンを注入してもらって使用できるようにします。

@Service
public class UserService {

	private final UserRepository userRepository;
//	UserRepositoryインタフェースのインスタンスを宣言します。
//  finalキーワードは一度割り当てられますと変更されないことを意味します。

	@Autowired
	public UserService(UserRepository userRepository) { // 生成子注入생성자 주입
		this.userRepository = userRepository;
	}

	@Transactional
	public User saveUser(User user) {// Userオブジェクトを因子として受け取り、データベースに保存するビジネスメソッドです。
		return userRepository.save(user);
	}

	// user Repository.save(user)を呼び出して実際のデータベース保存作業を
	// UserRepositoryに委任します。
	public List<User> findAllUser() {
//データベースに保存されているすべてのユーザーオブジェクトを照会するメソッド
		return userRepository.findAll();
//UserRepository findAll()メソッドを呼び出して、すべてのUserリストを取得します。
	}

	private Optional<User> findById(int id) {
		return userRepository.findById(id);
	}

	public List<User> searchUsers(String username) {
		if (username == null || username.isEmpty()) {
			return userRepository.findAll();
		} else {
			return userRepository.findByUsername(username).map(List::of).orElse(List.of());
		}
	}

	@Transactional
	public User updateUser(int id, User updatedUser) {
		// ID로 기존 사용자 찾기 findById(id) 메서드를 호출하여 Optional<User>를 받음
		// 해당 결과를 existingUserOptional이라는 변수에 저장
		Optional<User> existingUserOptional = findById(id);

		if (existingUserOptional.isPresent()) {// 사용자가 존재하는지 확인
			User existingUser = existingUserOptional.get();
			// Optionalの中にある実際のユーザオブジェクトを取得します。
			existingUser.setUsername(updatedUser.getUsername());
			existingUser.setPassword(updatedUser.getPassword());
			existingUser.setEmail(updatedUser.getEmail());
			existingUser.setUpdatedAt(LocalDateTime.now());

			return userRepository.save(existingUser);
			// 変更されたexisting Userオブジェクトをデータベースに保存します。
		} else {
			return null;
			// 該当IDのUserが存在しない場合、nullを返します
		}

	}

	@Transactional
	public void deleteUser(int id) {
		userRepository.deleteById(id);// 해당메서드 호출하여 Id 전달
		// 該当メソッドには戻り値がないので(void)、return文は必要ない。
	}

	public long countUsers() {
		return userRepository.count();
	}
}