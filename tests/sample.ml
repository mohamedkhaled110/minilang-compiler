// sample.ml — MiniLang end-to-end test

int counter := 0;
float pi := 3.14;
string greeting := "Hello, MiniLang";
bool flag := true;

int numbers[5];

int add(int a, int b)
{
    int result := a + b;
    return result;
}

int factorial(int n)
{
    if (n <= 1) then
        return 1;
    end
    return n * factorial(n - 1);
}

counter += 2;
int total := add(counter, 3);
write total;

if (flag && (counter > 0)) then
    write greeting;
else
    write "No greeting";
end

int i := 0;
while (i < 3) do
    write i;
    i += 1;
end

repeat
    counter -= 1;
until (counter == 0);

write factorial(5);

