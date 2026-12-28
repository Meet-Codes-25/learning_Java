public class LogicalOperator
{
public static void main(String[] args) 
{
int a=5;
int b=6;
int x=5;
int y=7;
//And operator denoted by &&
boolean result = a < b && a == x;
System.out.println(result); 
//Or operator denoted by ||
boolean result2 = a < b || a != y;
System.out.println(result2); 


// LOGICAL OPERATORS IN JAVA

// && (AND): True only when BOTH conditions are true.
// || (OR): True when AT LEAST ONE condition is true.
// !  (NOT): Reverses true to false and false to true.

// A      B       AND      OR       NOT A
// true   true    true     true     false
// true   false   false    true     false
// false  true    false    true     true
// false  false   false    false    true

}    
}
