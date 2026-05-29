<%--
  Created by IntelliJ IDEA.
  User: KoushikKolla(Ext)
  Date: 30-04-2026
  Time: 11:33
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" errorPage="myerrorpage.jsp" %>
<html>
<head>
    <title>Title</title>
</head>
<body>


<%!
    int rupeesToBitcoin(int rs){
        return rs * 2;
    }
    int rupeesToDoge(int rs){
        return rs * 3;
    }
%>

<%
    String rs = request.getParameter("rs");

    int rupees = 0;
    if(rs != null && !rs.isEmpty()){
        rupees = Integer.parseInt(rs);
        pageContext.setAttribute("rupees", rupees, PageContext.SESSION_SCOPE);
    }
%>

<h3><%= rupees %> rs = <%= rupeesToBitcoin(rupees) %> BTC</h3>
<h3><%= rupees %> rs = <%= rupeesToDoge(rupees) %> DOGE</h3>

<form action="usdconverter.jsp">
    <input type="submit" value="USD">
</form>
<%@ include file="footer.jsp" %>
</body>
</html>

