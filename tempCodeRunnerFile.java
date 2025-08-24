    public  void InsertStudents(){

        if ( length == GetCapacity() ){
            EditCapacity();
        }

        int index = FindEmptyIndex(); 


        Student obj = Arr[length] ;

        SetLength('+'); ;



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
