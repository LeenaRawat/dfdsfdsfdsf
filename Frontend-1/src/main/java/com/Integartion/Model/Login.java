package com.Integartion.Model;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;


@Entity
@Table(name ="Login")
public class Login {
	
		@Id
		@GeneratedValue(strategy = GenerationType.IDENTITY)
		private int loginid;
		private String email;
		private String password;
		
		public int getLoginid() {
			return loginid;
		}
		public void setLoginid(int loginid) {
			this.loginid = loginid;
		}
		public String getEmail() {
			return email;
		}
		public void setEmail(String email) {
			this.email = email;
		}
		public String getPassword() {
			return password;
		}
		public void setPassword(String password) {
			this.password = password;
		}
	

}
