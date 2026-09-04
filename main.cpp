#include<iostream>
using namespace std;

class employee {
  public:
  string Name;
  string Company;
  int Age;

  void IntroduceYourself()  {
    cout<<"Name - "<< Name <<endl;
    cout<<"Company - "<< Company <<endl;
    cout<<"Age - "<< Age <<endl;
  }
};

int main()  {
  employee emp;
  emp.Name = "Angkur";
  emp.Company = "NotYet";
  emp.Age = 23;
  emp.IntroduceYourself();

  employee emp2;
  emp2.Name = "Anik";
  emp2.Company = "bigbite";
  emp2.Age = 16;
  emp2.IntroduceYourself();

  //for 100 employee , we need write hundred times like this. now we will solve it using constructor
}  

