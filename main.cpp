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

  employee(string name, string company, int age) {
    Name = name;
    Company = company;
    Age = age;
  }
};

int main()  {
  employee emp = employee("Angkur", "NotYet", 23);
  emp.IntroduceYourself();

  employee emp2 = employee("friend", "Amazon", 37);
  emp2.IntroduceYourself();

// now we will solve it using constructor
}  

