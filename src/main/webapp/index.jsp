<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>Sistema de Pedidos</title>
</head>
<body>
<h1>Sistema de Pedidos</h1>
<br/>
<form action="form" method="post">
    <div>
        <label>Nombre del Cliente</label>
        <input type="text" id="nombre" name="nombre">
    </div>
    <div>
        <label>Producto</label>
        <input type="text" id="producto" name="producto">
    </div>
    <div>
        <label>Cantidad</label>
        <input type="number" id="cantidad" name="cantidad">
    </div>
    <div>
        <label>Precio</label>
        <input type="number" id="precio" name="precio">
    </div>
    <div>
        <input type="submit" value="enviar">
    </div>
</form>
</body>
</html>