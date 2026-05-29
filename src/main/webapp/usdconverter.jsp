<html>
<head>
    <title>Title</title>
</head>
<body>

<%!
    double rupeesToUSD(int rs){
        return rs * 0.010;
    }
%>

<%
    Integer rsObj = (Integer) pageContext.getAttribute("rupees", PageContext.SESSION_SCOPE);

    int rupees = 0;
    if (rsObj != null) {
        rupees = rsObj;
    }
%>

<h3><%= rupees %> rs = <%= rupeesToUSD(rupees) %> USD</h3>
<%@ include file="footer.jsp" %>
</body>
</html>