package com.example.demo1; //このクラスが属するパッケージを定義します。

import org.springframework.boot.SpringApplication; //Spring Bootアプリケーションを
//実行するために必要なクラスをインポートします。
import org.springframework.boot.autoconfigure.SpringBootApplication;
//このアノテーションは、3 つの重要なアノテーションを 1 つにまとめた便利なアノテーションです:
//    * @Configuration:このクラスをSpring設定クラスとして指定します。
//    * @Enable Auto Configuration: Spring Bootの自動構成機能を有効にしてクラスパスに
//      あるJAR従属性に基づいてSpringアプリケーションを自動的に構成します。 (例:
//      spring-boot-starter-webがあればTomcatを自動で設定)
//    * @Component Scan:現在のパッケージ(com.example.demo1)とその下位パッケージで@Component、
//      @Service、@Repository、@Controllerなどでアノテーションされたコンポーネントを探してSpringします
//      ウィーンで登録します。

@SpringBootApplication
public class Demo1Application {
	public static void main(String[] args) {
		SpringApplication.run(Demo1Application.class, args);
//		  メソッドを呼び出してSpring Boot
//        アプリケーションを起動します。 このメソッドが内蔵されたウェブサーバー(Tomcat)を開始し、Spring
//        コンテキストを初期化し、すべてのBeanをロードします。
	}
}
