<%-- 
    Document   : response
    Created on : 23/02/2026, 9:39:28 p. m.
    Author     : j8318
--%>

<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>

<html>
<head>
    <title>Respuesta</title>
</head>
<body>

<jsp:useBean id="student" scope="session"
             class="org.mypackage.hello.StudentHandler" />

<jsp:setProperty name="student" property="*" />

<h1>
    ${student.greeting}, ${student.name}!
</h1>

<p>
    Tu edad es: ${student.age} años.
</p>

</body>
</html>
