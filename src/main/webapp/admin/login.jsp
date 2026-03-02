<html>
<head>
<title>Admin Login</title>
</head>
<style>
body {
    display: flex;
    justify-content: center;
    align-items: center;
    height: 100vh;
    margin: 0;
}

h1 {
 font-size: 30px;
}

.admin-container {
    background-color: white;
    padding: 20px 25px;
    border: 1px solid gray;
    border-radius: 5px;
    width: 300px;
}

.admin-container h2 {
    text-align: center;
    margin-bottom: 15px;
    color: black;
}

label {
    display: block;
    margin-top: 10px;
    color: black;
}

input {
    width: 100%;
    padding: 8px;
    margin-top: 5px;
    border: 1px solid gray;
    border-radius: 3px;
}

button {
    width: 100%;
    padding: 10px;
    margin-top: 15px;
    border: none;
    background-color: darkgray;
    color: white;
    border-radius: 3px;
}
</style>
<body>
	<div class="admin-container">
		<h1>Admin Login</h1>
		<form action="login" method="post">
			<label for="username"> username</label><br /> 
			<input type="text" id="username" name="username" required/><br /> 
			<label for="password"> password</label><br /> 
			<input type="password" id="password" name="password" required/><br/>
			<button>submit</button>
		</form>
	</div>
</body>
</html>