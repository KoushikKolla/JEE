
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>sum of natural numbers</title>

</head>
<body>
<%
int sum=0;
for(int i=0;i<10;i++){
  sum=sum+i;
  out.print(sum+" ");
}
%>
</body>
</html>
