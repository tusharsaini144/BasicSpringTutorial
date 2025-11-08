package com.springcore.ci;

public class Certi {
	
public String CertificateName;

 public Certi(String name){
	this.CertificateName=name;
}

@Override
public String toString() {
	return this.CertificateName;
}

}
