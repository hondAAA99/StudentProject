
import java.util.Scanner;


public class MAIN{

    public static void main( String[] args ){

        System.out.println("please enter the capacity of students ") ;
        Scanner input = new Scanner(System.in);
        int capacity = input.nextInt();

        Array obj = new Array(capacity) ;

        
        while ( true ){
         System.out.println("enter number of operation you want :");
         System.out.println("1-insert student\n2-search student \n3-remove student\n4-Show all data\n0-exit program");

         char op = input.next().charAt(0);

         switch(op){
            case '1' :
                obj.InsertStudents();
                break ;
            case '2' :
                System.err.println("Enter the ID of the target student : ");
                int num = input.nextInt();
                obj.ShowStudentData(num);
                break ;
            case '3' :
                System.err.println("Enter the ID of the target student : ");
                int ID = input.nextInt();
                obj.RemoveStudent(ID);
                break ;

            case '4' :
                obj.ShowAllStudentsData();
                break;

            case '0' :
                return ;

         
        }
        }

    }
}

class Array {

    private static Student[] Arr = new Student[10] ;
    private static int Capacity ;
    private Scanner input = new Scanner(System.in);
    private static  int length ;


    Array(int capacity){
        if ( capacity > GetCapacity() ) {SetCapacity(capacity);
        Arr = new Student[capacity];
        }
        length = 0 ;

        for ( int i = 0 ; i<GetCapacity() ; i++ ){
                Arr[i] = new Student();
        }
    }

    private static void SetLength( char s ){
        if ( s == '-' ) length-- ;
        else length++ ;
    }

    public  static int GetLength(){
        return length ;
    }

    private  void SetCapacity(int c){
        Capacity = c ;
    }

    public static  int GetCapacity(){
        return Capacity ;
    }

    public  void InsertStudents(){

        SetLength('+'); ;
        if ( GetLength() > GetCapacity() ){

            EditCapacity();
        }

        int index = FindEmptyIndex();

         System.err.println(index); 


        Student obj = Arr[index] ;

        input.nextLine();
        System.out.println("please enter the student data : ");
        System.out.println("name : ") ; String n = input.nextLine();
        obj.SetName(n);

        System.out.println("Age : ") ; int a = input.nextInt();
        obj.SetAge(a);

        System.out.println("Year of birth : ") ; int y = input.nextInt();
        obj.SetYearOfBirth(y); input.nextLine() ;


        System.out.println("Grade : ") ; 
        String G = input.nextLine();
        obj.SetGrade(G); 

        System.out.println("GPA : ") ; String g = input.nextLine();
        obj.SetGPA(g);

        System.out.println("ID : ") ; int ID = input.nextInt();
        obj.SetID(ID);
        

    }

    private  void CopyArrayElements ( Student NewArray[] , int EndIndex ){ 
        for ( int i = 0 ; i<EndIndex ; i++ ){
            NewArray[i] = Arr[i] ; 
        }
    }

    private  int FindEmptyIndex (){

        if ( Arr[0].GetNull() == false ) return 0 ;

        else {
            for ( int i = 1 ; i<GetCapacity() ; i++ ){

                if ( Arr[i].GetNull() == false ) {
                    return i ;
            }
        }

        return EditCapacity();
    }
    }
    
    // check this
    //** */
    //** */
    //** */
    //** */
    public  int EditCapacity(){
        int StartIndex = GetCapacity() ;
        Student NewArray[] = new Student[GetCapacity()*2];
        SetCapacity(GetCapacity()*2);
        CopyArrayElements( NewArray , StartIndex );
        Arr = NewArray ;

        return StartIndex ;
    }

    public  void ShowStudentData( int key ){

        Student obj = FindStudent(key);

        if ( obj == null ) {
            System.out.println("the student does not shows in the system ");
            return ;
        }
    
        ShowDaata(obj);
      
    }

    private static void ShowDaata(Student obj){
        if ( obj == null ) return ;
        System.out.println(obj.GetName());
        System.out.println(obj.GetAge());
        System.out.println(obj.GetYearOfBirth());
        System.out.println(obj.GetGrade());
        System.out.println(obj.GetGPA());
    }

    public  Student GetArrObj( int index ){
        return  Arr[index] ;
    }

    public static Student FindStudent( int ID ){
        for ( int i = 0 ; i<GetLength(); i++ ){
            if ( ID == Arr[i].GetID() ){
                return Arr[i] ;
            }
        }
        return null ; 
    }

    private static void ArrRearrange(){
        for ( int i = 0 ; i<GetLength() ; i++ ){
            if ( Arr[i] == null ){
                Arr[i] = Arr[i+1] ;
                Arr[i+1] = null ;
            }
        }
    }

    private static boolean IsEmpty(){
        if ( GetLength() == 0 ) return true ;
        else return false ;
    }

    public static void RemoveStudent( int ID ){
        int index = FindIndex(ID) ; 
        SetLength('-') ;

        if ( index == -1 ){
            System.out.println("this student does not shows up at the system ");
        }

        Arr[index] = null ;
        ArrRearrange();
        
    }

    private static int FindIndex( int ID ){
        Student obj = FindStudent(ID) ;

        for ( int i = 0 ; i<GetLength() ; i++ ){
            if ( obj == Arr[i] ){
                return i ;
            }
        }

        return -1 ;
    }

    public static void ShowAllStudentsData(){
        for ( int i = 0 ; i<GetLength() ; i++ ){
            ShowDaata(Arr[i]);
        }
    }
}



class Student  {

    private  String Name ;
    private  int Age ;
    private  int YearOfBirth ;
    private  String Grade ;
    private  String GPA ;
    private  int ID ;
    private  boolean Null ;

    Student(){
        Null = false ;
        Name = "";
        Age = 0 ;
        YearOfBirth = 0000 ;
        Grade = "0" ;
        GPA = "0.0" ;
        ID = 0 ;
    }

    public  boolean GetNull(){
        return Null ;
    }

    public  void SetName(String n){
        Name = n ; Null = true ;
    }
    public  void SetAge(int n){
        Age = n ;
    }
    public  void SetYearOfBirth(int n){
        YearOfBirth = n ;
    }
    public  void SetGrade(String n){
        Grade = n ;
    }
    public  void SetGPA(String n){
        GPA = n ;
    }
    public  void SetID(int n){
        ID = n ;
    }

    public  String GetName(){
        return Name ;
    }
    public  int GetAge(){
        return Age ;
    }
    public  int GetYearOfBirth(){
        return YearOfBirth ;
    }
    public  String GetGrade(){
        return Grade ;
    }
    public  String GetGPA(){
        return GPA ;
    }
    public  int GetID(){
        return ID ;
    }

}