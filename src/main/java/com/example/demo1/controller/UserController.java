package com.example.demo1.controller;

import java.util.List;

import org.primefaces.event.RowEditEvent;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.context.annotation.RequestScope;

import com.example.demo1.domain.User;
import com.example.demo1.service.UserService;

import jakarta.annotation.PostConstruct;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Named;

@Named("userController") // このアノテーションは、このクラスをJSFが管理するビーン(Managed Bean)として登録します
@RequestScope
//このBeanのスコープ（Scope）をRequestScopeに設定します。
//これはHTTP要請が入るたびにUserControllerの新しいインスタンスが生成され、
//要請が終わると消滅するという意味です。 
//ウェブ フォーム データのように、リクエストごとに独立した状態を維持する時に有用.
public class UserController {

	private final UserService userService;
	// UserServiceの注入を受けてビジネスロジックを呼び出します

	private String username;
	private String password;
	private String email;
	private List<User> users;
	private String searchUsername;
	private long userCount;
	// これらのフィールドはindex.xhtmlの入力フィールド(p:inputText、p:password)とバインディングされます。

	@Autowired
	public UserController(UserService userService) {
		this.userService = userService;
	}

	public String register() {
//(p:command Button)がクリックされたときに呼び出されるメソッド
		User user = new User(username, password, email);
		// username、password、emailを使用してUserオブジェクトを生成
		userService.saveUser(user);

		this.users = userService.findAllUser(); // 리스트를 새로고침
		this.userCount = userService.countUsers(); // Update user count
		this.username = null;
		this.password = null;
		this.email = null;
		return null;
		// return null;はJSFに現在のページに留まるよう指示します
	}

	@PostConstruct
	public void init() {
		this.users = userService.findAllUser();
		this.userCount = userService.countUsers(); // Initialize user count
	}

	public List<User> getUsers() {
		return users;
	}

	public void search() {
		this.users = userService.searchUsers(searchUsername);
	}

	public void clearSearch() {
		this.searchUsername = null;
		this.users = userService.findAllUser();
	}

	public void onRowEdit(RowEditEvent<User> event) {
		User user = event.getObject();
		userService.updateUser(user.getId(), user);
		this.users = userService.findAllUser();// 리스트를 새로고침
		this.userCount = userService.countUsers(); // Update user count
		FacesContext.getCurrentInstance().addMessage(null, new FacesMessage("User Edited", "ID" + user.getId()));

	}

//	public String updateUser(User userToUpdate) {
//		userService.updateUser(userToUpdate.getId(), userToUpdate);
//		// Userオブジェクトを因子として受け取ります。
//		// userToUpdateオブジェクトにはidが含まれている必要があります。
//		this.users = userService.findAllUser();// リストを更新して変更事項を反映
//		return null; // 現在のページにとどまる
//	}

	public void deleteUser(int id) {
		userService.deleteUser(id);
		this.users = userService.findAllUser();
		this.userCount = userService.countUsers(); // Update user count
	}

	// Getter & Setter
	// 例えば、value="#{userController.username}"はgetUsername()を呼び出して値を読み、
	// setUsername()を呼び出して値を設定します
	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getSearchUsername() {
		return searchUsername;
	}

	public void setSearchUsername(String searchUsername) {
		this.searchUsername = searchUsername;
	}

	public long getUserCount() {
		return userCount;
	}
}