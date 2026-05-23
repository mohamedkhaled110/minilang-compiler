counter = 0
pi = 3.14
greeting = "Hello, MiniLang"
flag = true
label add
t1 = a + b
result = t1
return result
label factorial
t2 = n <= 1
if t2 goto L2_then
goto L2
L2_then:
return 1
goto L1
L2:
L1:
t3 = n - 1
param t3
t4 = call factorial, 1
t5 = n * t4
return t5
t6 = counter + 2
counter = t6
param counter
param 3
t7 = call add, 2
total = t7
print total
t8 = counter > 0
t9 = flag && t8
if t9 goto L4_then
goto L4
L4_then:
print greeting
goto L3
L4:
print "No greeting"
L3:
i = 0
L5:
t10 = i < 3
if t10 goto L6
goto L7
L6:
print i
t11 = i + 1
i = t11
goto L5
L7:
L8:
t12 = counter - 1
counter = t12
t13 = counter == 0
if t13 goto L9
goto L8
L9:
param 5
t14 = call factorial, 1
print t14
