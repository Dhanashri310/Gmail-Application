package method;

public class Mail {
private String sender;
private String reciver;
private String subject;
private String body;
public Mail(String sender,String reciver,String subject,String body) {
  super();
  this.sender=sender;
  this.reciver=reciver;
  this.subject=subject;
  this.body=body;
  
}
public void getMailInfo() {
  System.out.println("*** Mail***");
  System.out.println("Reciever:"+reciver);
  System.out.println("sender:"+sender);
  System.out.println("subject:"+subject);
  System.out.println("body:"+body);
}
public String getReceiverMail() {
  return this.reciver;
}
public void setRecevierMail(String newReceiverMail) {
  this.reciver=newReceiverMail;
}
public void setSubject(String newSubject) {
  this.subject=newSubject;
  
}
public void setBody(String newBody) {
  this.body=newBody;
}
public String getSender() {
  return this.sender;
}

}
