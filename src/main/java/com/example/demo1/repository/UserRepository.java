package com.example.demo1.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo1.domain.User;

@Repository // このアノテーションは、このインターフェースがデータアクセス層(Repository)のコンポーネントであることを示しています
//Springに知らせます。
public interface UserRepository extends JpaRepository<User, Integer> {
	Optional<User> findByUsername(String username);
}
//UserRepositoryはインターフェースで宣言されます。
//JpaRepositoryを継承することで、Userエンティティに対する様々なデータベース作業を行います
//メソッド(例:save()、findById()、findAll()、delete())を自動的に提供されます。
//1番目のタイプ（User）はリポジトリが扱うエンティティクラス、
//2番目のタイプ（Integer）は当該エンティティの基本キー（ID）のタイプを指定します