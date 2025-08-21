package com.example.demo1.domain;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity // このクラスがJPAエンティティであることを示します。 つまり、データベース テーブルとマッピングされる
//オブジェクトであることをJPA(Hibernate)に知らせます。
@Table(name = "users") // このエンティティがマッピングされるデータベーステーブルの名前をusersにします
//指定します。 （もし指定しなければ、クラス名であるUserがデフォルト値として使用されます。）
public class User {
	@Id // フィールドがテーブルの基本キー（Primary Key）であることを示します。
	@GeneratedValue(strategy = GenerationType.IDENTITY) // デフォルト キーの値がDBに表示されます
	// によって自動的に生成されるようにします。
	private int id;

	@Column(nullable = false, unique = true, length = 50) // フィールドがマッピングされるカラムのプロパティを定義します。
	private String username;
//	* nullable = false:該当カラムがNULL値を許可しないことを意味します。
//	* unique = true:該当カラムの値が唯一であることを意味します(重複は許可しません)。
//	* length = 50:該当カラムの最大長さを指定します。
	@Column(nullable = false, length = 200)
	private String password;
	@Column(nullable = false, unique = true, length = 100)
	private String email;

	private LocalDateTime createdAt;
	private LocalDateTime updatedAt; // 作成および最後の更新時間を記録します。

	public User() { // オブジェクトを作成するときに使用されます。
	}

	public User(String username, String password, String email) {
//username、password、emailを受信してオブジェクトを初期化しますcreated Atを現在の時間に設定します。
		this.username = username;
		this.password = password;
		this.email = email;
		this.createdAt = LocalDateTime.now();
	}

//Getter及びSetterメソッド:各フィールドの値を読み込み(get)、設定(set)するのに使用されます。 
//JPAよりエンティティのデータを操作するときにこれらのメソッドを使用します。
	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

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

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

	public LocalDateTime getUpdatedAt() {
		return updatedAt;
	}

	public void setUpdatedAt(LocalDateTime updatedAt) {
		this.updatedAt = updatedAt;
	}

}