package method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;
public class Gmail {
ArrayList<User> userList=new ArrayList<>();
public void launchApplication() {
  for(; ;) {
    System.out.println("\n *** welcome to gmail***");
    System.out.println("1.create Account");
    System.out.println("2.Login");
    System.out.println("3.Exit");
    System.out.print("\n Enter your choice:");
    int option =new Scanner(System.in).nextInt();
    switch (option) {
    case 1 -> createAccount();
    case 2 -> login();
    case 3 -> System.exit(0);
    default -> System.out.println("\n Invalid option");
    }
  }
}
private void login() {
  System.out.println("\n Login module");
  System.out.println("Email Id:");
  String userMail= new Scanner(System.in).next();
  if(!(userMail.endsWith("@gmail.com"))) {
    userMail+="@gmail.com";
    
  }
  System.out.print("Password");
  String userPassword=new Scanner(System.in).next();
  for(User user :userList) {
    if(userMail.equals(user.getMail()) && userPassword.equals(user.getPassword()))
    {
      homePage(user);
    }
  }
  System.out.println("\n Inavalis cred \n");
}
private void createAccount() {
  System.out.println("\n create account module");
  System.out.print("First name:");
  String firstName= new Scanner(System.in).next();
  System.out.print("Last Name:");
  String lastName= new Scanner(System.in).next();
  System.out.print("Contact:");
  long contact= new Scanner(System.in).nextLong();
  String mail=null;
  outerLoop: for(; ;) {
    System.out.print("Email: ");
    mail=new Scanner(System.in).next();
    for(User ele:userList) {
      if(mail.equals(ele.getMail())) {
        System.out.println("\n mail id already exist \n");
        String [] suggestion = suggestions(firstName);
        int srno=1;
        for(String newMailId:suggestion) {
          System.out.println(srno++ +":"+newMailId);
        }
        System.out.println("4.No-Suggestion");
        System.out.print("\nEnter the srno");
        int opt=new Scanner(System.in).nextInt();
        if(opt==1) {
          mail=suggestion[0];
          break outerLoop;
        }
        else if(opt==2) {
          mail=suggestion[1];
          break outerLoop;
        }
        else if(opt==3) {
          mail=suggestion[2];
          break outerLoop;
        }
//        System.out.println(Arrays.toString(suggestion));
        continue outerLoop;
      }
    }
    break;
  }
  System.out.print("DOB :");
  String dob=new Scanner(System.in).next();
  System.out.print("Password");
  String password= new Scanner(System.in).next();
  User newUser=new User(firstName + " "+ lastName,contact,mail,dob,password);
  userList.add(newUser);
  
}
private String[] suggestions(String name) {
  String[] suggestion=new String[3];
  for(int i=0;i<=2;i++) {
    String randomNumber= "";
    for(int j=1;j<=4;j++) {
      int dgt= (int) (Math.random() * 10);
      randomNumber +=dgt;
      
    }
    String gmail=name + randomNumber + "@gmail.com";
    for(User ele : userList) {
      if(gmail.equals(ele.getMail())) {
        i--;
        continue;
      }
    }
    suggestion[i]= gmail;
    
  }
  return suggestion;
  
}
private void homePage(User user) {
  for(; ;) {
    System.out.println("\n *** Home page Module ***\n");
    System.out.println("1.Compose Mail");
    System.out.println("2.Draft");
    System.out.println("3.Send Mail");
    System.out.println("4.Inbox Mail");
    System.out.println("5.All Mail");
    System.out.println("6.Starred Mail");
    System.out.println("7.Logout");
    System.out.print("Enter an option");
    int option= new Scanner(System.in).nextInt();
    switch(option) {
    case 1-> composeMail(user);
    case 2-> draftModule(user);
    case 3->sendModule(user);
    case 4-> inboxModule(user);
    case 5-> allMailModule(user);
    case 6-> starredMailModule(user);
    case 7-> logout(user);
    }
    
  }
}
private void logout(User user) {
  System.out.println("\n Thank you "+ user.getName()+" for using gmail\n");
  launchApplication();
  
}

private void starredMailModule(User user) {
  System.out.println("\n inp \n");
  
}
private void allMailModule(User user) {
  System.out.println("\n All mail module\n");
  sendModule(user);
  System.out.println("**************************");
  inboxModule(user);
}
private void inboxModule(User user) {
  System.out.println("\n Inbox module\n");
  ArrayList<Mail> inboxList=user.getInboxMail();
  for(Mail ele: inboxList) {
    ele.getMailInfo();
    System.out.println("-----------------------------");
  }
}
  private void sendModule(User user) {
    System.out.println("\n Send module\n");
    ArrayList<Mail> sendList=user.getSendMail();
    for(Mail ele: sendList) {
      ele.getMailInfo();
      System.out.println("-----------------------------");
    }
  
}
  private void draftModule(User user) {
    System.out.println("\n Draft mail module\n");
    ArrayList<Mail> draftList=user.getDraftMail();
    if(draftList.size()==0) {
      System.out.println("\n No Drafts Found \n");
      return;
    }
    int srno=1;
    for(Mail ele: draftList) {
      System.out.println("SRNO DRAFTS :"+srno++);
      ele.getMailInfo();
      System.out.println("-----------------------------");
    }
    System.out.print("\nDo U Want/Edit a draft (YES/NO):");
    String resp=new Scanner(System.in).next();
    if(resp.equalsIgnoreCase("YES")) {
      System.out.print("\n Enter the srno:");
      int num=new Scanner(System.in).nextInt();
      Mail editSend=draftList.get(num-1);
      System.out.print("Do you want to\n1.Edit \n2.Send: ");
      int opt=new Scanner(System.in).nextInt();
      if(opt==1) {
        editDraft(editSend);
      }
      else if(opt==2) {
        user.sendMail(editSend);
        String toUserMail = editSend.getReceiverMail();
        User toUserObject=null;
        for(User ele:userList) {
          if(ele.getMail().equals(toUserMail)) {
            toUserObject= ele;
          }
        }
        toUserObject.inboxMail(editSend);
        draftList.remove(num-1);
        System.out.println("\nMAIL HAS BEEN SEND SUCCEFULLY");
      }
    }
  
}
  
  private void editDraft(Mail editSend) {
    System.out.println("\n Edit draft module \n");
    editSend.getMailInfo();
    System.out.print("\nWhat do you want to edit:");
    System.out.println("1.To \n2.Subject\n3.Body");
    System.out.print("\n Enter your option:");
    int opt= new Scanner(System.in).nextInt();
    User toUser= null;
    for(User ele :userList) {
      if(editSend.getReceiverMail().equals(ele.getMail())) {
        toUser=ele;
        break;
      }
    }
    switch(opt) {
    case 1 -> {
      outerLoop: for(;;) {
        System.out.print("To:");
        String toMail= new Scanner(System.in).next();
        for(User ele : userList) {
          if(toMail.equals(ele.getMail())) {
            editSend.setRecevierMail(toMail);
            toUser=ele;
            break outerLoop;
          }
        }
        System.out.println("\n User not found \n");
        
      }
      break;
    }
    case 2 ->{
      System.out.print("\nEnter subject:");
      String newSubject =new Scanner(System.in).nextLine();
      editSend.setSubject(newSubject);
      break;
    }
    case 3 ->{
      System.out.print("\nEnter Body:");
      String newBody = new Scanner(System.in).nextLine();
      editSend.setBody(newBody);
      break;
    }default ->System.out.println("\n Invalid option\n");
    }
    User fromUser=null;
    for(User ele :userList) {
      if(editSend.getSender().equals(ele.getMail())) {
        fromUser =ele;
        break;
      }
    }
    fromUser.sendMail(editSend);
    toUser.inboxMail(editSend);
    int srno=1;
    ArrayList<Mail>draftList=fromUser.getDraftMail();
    for(Mail ele : draftList) {
      if(ele.equals(editSend)) {
        break;
      }
      srno++;
    }
    fromUser.getDraftMail().remove(srno-1);
    System.out.println("\nMail has been send successfully from draft\n");
    
  }
  private void composeMail(User user) {
    User toUser=null;
    System.out.println("\n compose mail \n");
    System.out.println("From :" +user.getMail());


outerLoop: for (;;) {
      System.out.print("To: ");
      String toMail= new Scanner(System.in).next();
      for(User ele:userList) {
        if(toMail.equals(ele.getMail())) {
          toUser=ele;
          break outerLoop;
        }
      }
      System.out.println("\n User not found\n");
      
    }
    System.out.print("Subject");
    String subject= new Scanner(System.in).nextLine();
    System.out.print("Body:");
    String body=new Scanner(System.in).nextLine();
    Mail newMail= new Mail(user.getMail(),toUser.getMail(),subject,body);
    System.out.println("Do you want to send");
    String resp=new Scanner(System.in).next();
    if(resp.equalsIgnoreCase("YES")) {
      user.sendMail(newMail);
      toUser.inboxMail(newMail);
//      System.out.println("\nMail has been send successfully\n");
    }
    else {
      user.draftMail(newMail);
    }
  }
  
}
