package bank;
import java.util.*;
import java.util.Random;
import java.io.*;
class Transaction{
    int accno;
    String type;
    double amount;
    String date;
    Transaction next;
    Transaction(int accno,String type,double amount,String date){
        this.accno=accno;
        this.type=type;
        this.amount=amount;
        this.date=date;
        this.next=null;
    }
}
class Acc{
	int accno;
	String name;
	int bcode;
	int type;
	double balance;
	double minBalance;
	double interestrate;
	double salary;
	Acc(int accno,String name,int bcode,int type,double balance,double minBalance,double interestrate,double salary){
		this.accno=accno;
		this.name=name;
		this.bcode=bcode;
		this.type=type;
		this.balance=balance;
		this.minBalance=minBalance;
		this.interestrate=interestrate;
		this.salary=salary;
	}
String usertype() {
	switch(type) {
	case 1: return "Savings";
	case 2: return "Current";
	case 3: return "Fixed Deposit";
	case 4: return "Recurring Deposit";
	default: return "Invalid";
	}
}
public String toString() {
    return "Account Number: " + accno +
           "\nName: " + name +
           "\nBalance: " + balance +
           "\nType: " + usertype() +
           "\nMinimum Balance: " + minBalance +
           "\nBranch Code: " + bcode +
           "\nInterest Rate: " + interestrate +
           "\nSalary: " + salary;
}}
class Bank{
	Acc[] user=new Acc[200];
	int c=0;
	Random R = new Random();
	Transaction head=null;
	Stack<Transaction> undoStack = new Stack<>();
	Stack<Transaction> redoStack = new Stack<>();
	Queue<Integer> customerQueue = new LinkedList<>();
	int generator() {
		return 100000000 + R.nextInt(900000000);
	}
	void savefile() {
	    try {
	        FileWriter fw = new FileWriter("C:\\Users\\Kuppala Jasmitha\\OneDrive\\Documents\\bankmanagement.txt");
	        for(int i = 0; i < c; i++) {
	            Acc a = user[i];
	            fw.write(a.accno + ","+
	                     a.name + ","+
	                     a.bcode + ","+
	                     a.usertype() + ","+
	                     a.balance + ","+
	                     a.minBalance + ","+
	                     a.interestrate + ","+
	                     a.salary + "\n");
	        }
	        fw.close();
	    }
	    catch(Exception e) {
	        System.out.println("Error in saving file");
	    }
	}
	//loadfile
     void loadfile() {
     try {
    	File f = new File("C:\\Users\\Kuppala Jasmitha\\OneDrive\\Documents\\bankmanagement.txt");
              if (!f.exists()) {
    	            return;
    	        }
    	        FileReader fr = new FileReader(f);
    	        String l = "";
    	        int ch;
    	        while ((ch = fr.read()) != -1) {
    	            if (ch != '\n') {
    	                l += (char) ch;
    	            } else {
    	                String index[] = l.split(",");
                int accno = Integer.parseInt(index[0]);
    	        String name = index[1];
    	        int bcode = Integer.parseInt(index[2]);
    	        String typeStr = index[3];
    	        int type = 0;
    	        if(typeStr.equals("Savings")) type = 1;
    	        else if(typeStr.equals("Current")) type = 2;
    	        else if(typeStr.equals("Fixed Deposit")) type = 3;
    	        else if(typeStr.equals("Recurring Deposit")) type = 4;
    	        double balance = Double.parseDouble(index[4]);
    	        double minBalance = Double.parseDouble(index[5]);
    	        double IR = Double.parseDouble(index[6]);
    	        double salary = Double.parseDouble(index[7]);
    	        user[c] = new Acc(accno, name, bcode, type,balance, minBalance, IR, salary);
    	              c++;
    	              l = "";
    	            }
    	        }
    	        if (!l.equals("")) {
    	     String data[] = l.split(",");
             int accno = Integer.parseInt(data[0]);
    	     String name = data[1];
    	     int bcode = Integer.parseInt(data[2]);
    	     String typeStr = data[3];
    	     int type = 0;
    	     if(typeStr.equals("Savings")) type = 1;
    	     else if(typeStr.equals("Current")) type = 2;
    	     else if(typeStr.equals("Fixed Deposit")) type = 3;
    	     else if(typeStr.equals("Recurring Deposit")) type = 4;
    	     double balance = Double.parseDouble(data[4]);
    	     double minBalance = Double.parseDouble(data[5]);
    	     double IR = Double.parseDouble(data[6]);
    	     double salary = Double.parseDouble(data[7]);
    	     user[c] = new Acc(accno, name, bcode, type,balance, minBalance, IR, salary);
    	            c++;
    	        }
    	        fr.close();
    	    } catch (Exception e) {
    	        System.out.println("Error loading file.");
    	    }
    	}
	//creating 
void createAc() {
	Scanner sc= new Scanner(System.in);
	if(c>=user.length) {
		System.out.println("Bank is Full");
		return;
	}
	else {
		System.out.println("Enter Your Name:");
		String name=sc.nextLine();
		System.out.println("Enter Branch Code: ");
		int bcode=sc.nextInt();
		System.out.println("Select Account Type:\n1.Savings Account\n2.Current Account\n3.Fixed Deposit Account\n4.Recurring Deposit Account");
		int type=sc.nextInt();
	    double minbalance=0;
	    double IR=0;
	    switch(type) {
	    case 1: minbalance=1000;
	            System.out.println("For a Savings account Minimum balnace required:"+minbalance);
	            IR=4.0;break;
	    case 2: minbalance=5000;
	            System.out.println("For a Current accountMinimum Balnace required:"+minbalance);
	            IR=0.0;break;
	    case 3: minbalance=10000;
	            System.out.println("For a Fixed Deposit account Minimum Balnace required:"+minbalance);
	            IR=6.5;break;
	    case 4:minbalance=2000;
	           System.out.println("For a Recurring Deposit account Minimum Balnace required:"+minbalance);
	           IR=5.5;
	           break;
	    default: System.out.println("Invalid Type");return;
	    }
	    System.out.println("Enter Initial Balance:");
		double balance=sc.nextInt();
		if(balance<minbalance) {
			System.out.println("Account creation failed! Initial deposit is less than the required minimum balance.");
			return;
		}
		System.out.println("Enter Monthly Salary:");
		double salary = sc.nextDouble();
		int accno=generator();
		System.out.println("Congratulations! Your bank account has been successfully created.\nYour Account number is: "+accno);
		user[c]=new Acc(accno,name,bcode,type,balance,minbalance,IR,salary);
		c++;
		addTransaction(accno,"Initial Deposit",balance);
		savefile();
	}
	}
	Acc search(int accno){
		for(int i=0;i<c;i++) {
			if(user[i].accno==accno) {
				return user[i];
			}
		}
		return null;
	}
	//Deposit
	void deposit() {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Account Number: ");
		int index=sc.nextInt();
		Acc D=search(index);
		if(D==null) {
			System.out.println("Account not found");
			return;
		}
		else {
			System.out.println("Enter the Deposit Amount:");
			double Depo=sc.nextDouble();
			if(Depo<=0){
			    System.out.println("Invalid deposit amount");
			    return;
			}
			D.balance+=Depo;
			addTransaction(D.accno,"Deposit",Depo);
			savefile();
			System.out.println("Deposit Successfull!");
			System.out.println("Current Balance:"+D.balance);
		}	
}
//Withdraw
	void withdraw() {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Account Number:");
		int index=sc.nextInt();
		Acc W=search(index);
		if(W==null) {
			System.out.println("Account not Found");
			return;
		}
		else {
			System.out.println("Enter the Withdraw Amount:");
			double with=sc.nextDouble();
			if(W.balance-with>=W.minBalance) {
			W.balance-=with;
			addTransaction(W.accno,"Withdraw",with);
			savefile();
			System.out.println("Withdraw Successfull!");
			System.out.println("Current Balance:"+W.balance);
		}
			else {
				System.out.println("Minimum balance violation!");
			}
		}
		}
	void checkBalance() {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Account Number: ");
		int index=sc.nextInt();
		Acc S=search(index);
		if(S==null) {
			System.out.println("Account not found!");
			return;
		}
		else {
			System.out.println("Current Balance: "+S.balance);
		}
	}
	void accdetails() {
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter Account Number:");
	    int index= sc.nextInt();
	    Acc A = search(index);
	    if (A == null) {
	        System.out.println("Account not found!");
	        return;
	    } else {
	        System.out.println("====== Account Details ======");
	        System.out.println(A);  
	    }
	}
	void addTransaction(int accno,String type,double amount){
	    String date = java.time.LocalDate.now().toString();
	    Transaction newT = new Transaction(accno,type,amount,date);
	    undoStack.push(newT);
	    redoStack.clear();
	    if(head==null){
	        head=newT;
	    }
	    else{
	        Transaction temp=head;
	        while(temp.next!=null){
	            temp=temp.next;
	        }
	        temp.next=newT;
	    }
	    //save to file
	    try{
	    	FileWriter fw = new FileWriter("transactions1.txt",true);
	        fw.write(accno+","+type+","+amount+","+date+"\n");
	        fw.close();
	    }
	    catch(Exception e){
	        System.out.println("Transaction save error");
	    }
	}
	void showTransactions(){
	    Scanner sc=new Scanner(System.in);
	    System.out.println("Enter Account Number:");
	    int acc=sc.nextInt();
	    try{
	        BufferedReader br=new BufferedReader(
	        new FileReader("transactions1.txt"));
	        String line;
	        System.out.println("Transaction History:");
	        while((line=br.readLine())!=null){
	            String data[]=line.split(",");
	            if(Integer.parseInt(data[0])==acc){
	                System.out.println("Type: "+data[1]+"  Amount: "+data[2]+"  Date: "+data[3]);
	            }
	        }
	        br.close();
	    }
	    catch(Exception e){
	        System.out.println("Error reading transactions");
	    }
	}
	void undoTransaction(){
	    if(undoStack.isEmpty()){
	        System.out.println("No transaction to undo");
	        return;
	    }
	    Transaction t = undoStack.pop();
	    Acc A = search(t.accno);

	    if(A == null){
	        System.out.println("Account not found");
	        return;
	    }
	    if(t.type.equals("Deposit")){
	        A.balance -= t.amount;
	        System.out.println("Undo Successful: Deposit reversed");
	    }
	    else if(t.type.equals("Withdraw")){
	        A.balance += t.amount;
	        System.out.println("Undo Successful: Withdraw reversed");
	    }
	    redoStack.push(t);
	    removeLastTransactionFromFile();
	    savefile();
	    System.out.println("Updated Balance: " + A.balance);
	}
	void redoTransaction(){
	    if(redoStack.isEmpty()){
	        System.out.println("No transaction to redo");
	        return;
	    }
	    Transaction t = redoStack.pop();
	    Acc A = search(t.accno);
	    if(A == null){
	        System.out.println("Account not found");
	        return;
	    }
	    if(t.type.equals("Deposit")){
	        A.balance += t.amount;
	    }
	    else if(t.type.equals("Withdraw")){
	        A.balance -= t.amount;
	    }
	    undoStack.push(t);
	    try{
	        FileWriter fw = new FileWriter("transactions1.txt", true);
	        fw.write(t.accno + "," + t.type + "," + t.amount + "," + t.date + "\n");
	        fw.close();
	    }catch(Exception e){
	        System.out.println("Redo file write error");
	    }
	    savefile();
	    System.out.println("Redo successful");
	    System.out.println("Balance: " + A.balance);
	}
	void updateTransactionFile(){
	    try{
	        FileWriter fw = new FileWriter("transactions1.txt");
	        Transaction temp = head;
	        while(temp != null){
	            fw.write(temp.accno+","+temp.type+","+temp.amount+","+temp.date+"\n");
	            temp = temp.next;
	        }
	        fw.close();
	    }
	    catch(Exception e){
	        System.out.println("Transaction update error");
	    }
	}
	void removeLastTransaction(){
	    if(head == null)
	        return;
	    if(head.next == null){
	        head = null;
	        return;
	    }
	    Transaction temp = head;
	    while(temp.next.next != null){
	        temp = temp.next;
	    }
	    temp.next = null;
	}
	void removeLastTransactionFromFile(){
	    try{
	        File file = new File("transactions1.txt");
	        BufferedReader br = new BufferedReader(new FileReader(file));
	        ArrayList<String> lines = new ArrayList<>();
	        String line;
	        while((line = br.readLine()) != null){
	            lines.add(line);
	        }
	        br.close();
	        if(!lines.isEmpty()){
	            lines.remove(lines.size() - 1); // remove last transaction
	        }
	        FileWriter fw = new FileWriter(file);
	        for(String l : lines){
	            fw.write(l + "\n");
	        }
	        fw.close();
	    }catch(Exception e){
	        System.out.println("Error updating transaction file");
	    }
	}
	void takeToken(){
	    Scanner sc = new Scanner(System.in);
	    System.out.println("Enter Account Number:");
	    int acc = sc.nextInt();
	    Acc A = search(acc);
	    if(A == null){
	        System.out.println("Account not found. Cannot issue token.");
	        return;
	    }
	    customerQueue.add(acc);
	    saveQueue();
	    System.out.println("Token issued to " + A.name);
	}
	void processLoan(){
	    if(customerQueue.isEmpty()){
	        System.out.println("No customers waiting.");
	        return;
	    }
	    Scanner sc = new Scanner(System.in);
	    int acc = customerQueue.poll();
	    Acc A = search(acc);
	    if(A == null){
	        System.out.println("Account not found for loan processing.");
	        return;
	    }
	    System.out.println("Processing loan for: " + A.name);
	    System.out.println("Enter Loan Amount:");
	    double loan = sc.nextDouble();
	    double maxLoan = A.salary * 12;
	    if(loan <= maxLoan){
	        System.out.println("Loan Approved for " + A.name);
	    } 
	    else{
	        System.out.println("Loan Rejected. Loan amount exceeds salary eligibility.");
	    }
	    saveQueue();
	}
	void showWaitingCustomers(){
	    if(customerQueue.isEmpty()){
	        System.out.println("No customers in queue.");
	        return;
	    }
	    System.out.println("Customers waiting:");

	    for(int acc : customerQueue){
	        Acc A = search(acc);
	        if(A != null){
	            System.out.println(A.name + " (Acc No: " + acc + ")");
	        }
	        else{
	            System.out.println("Unknown account in queue: " + acc);
	        }
	    }
	}
	void saveQueue(){
	    try{
	        FileWriter fw = new FileWriter("C:\\Users\\Kuppala Jasmitha\\OneDrive\\Documents\\queues.txt");
	        for(int acc : customerQueue){
	            Acc A = search(acc);
	            if(A != null){
	                fw.write(acc + "," + A.name + "\n");
	            }
	        }
	        fw.close();
	    }
	    catch(Exception e){
	        System.out.println("Queue save error");
	    }
	}
	void loadQueue(){
	    try{
	        File f = new File("C:\\Users\\Kuppala Jasmitha\\OneDrive\\Documents\\queues.txt");
	        if(!f.exists()){
	            return;
	        }
	        BufferedReader br = new BufferedReader(new FileReader(f));
	        String line;

	        while((line = br.readLine()) != null){
	            String data[] = line.split(",");
	            int acc = Integer.parseInt(data[0]);
	            customerQueue.add(acc);
	        }
	        br.close();
	    }
	    catch(Exception e){
	        System.out.println("Queue load error");
	    }
	}
}
public class BankManagement {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
        Scanner sc= new Scanner(System.in);
        Bank obj=new Bank();
        obj.loadfile();
        obj.loadQueue();
        String cont;
        do {
        System.out.println("======Bank Menu======\n1.Create Account\n2.Deposit\n3.Withdraw\n4.Check Balance\n5.Account Details\n6.Transaction History\n7.Undo Last Transaction\n8.Redo Transaction\n9.Take Token\n10.Process Loan\n11.Show Token Requests\n12.Exit\nEnter Choice: ");	    
        int choice=sc.nextInt();
	    switch(choice) {
	    case 1:obj.createAc();break;
	    case 2:obj.deposit();break;
	    case 3:obj.withdraw();break;
	    case 4:obj.checkBalance();break;
	    case 5:obj.accdetails();break;
	    case 6:obj.showTransactions(); break;
	    case 7:obj.undoTransaction(); break;
	    case 8:obj.redoTransaction(); break;
	    case 9:obj.takeToken(); break;
	    case 10:obj.processLoan(); break;
	    case 11:obj.showWaitingCustomers(); break;
	    case 12:System.out.println("Thank you!");
	           return;
	    default: System.out.println("Invalid Choice!");
	    }
	    System.out.println("Enter YES/yes to Continue");
	    cont=sc.next();
        }while(cont.equals("YES")||cont.equals("yes"));
        System.out.println("Thank you!");
	}
}