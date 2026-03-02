<html>
<head>
<title>contactus</title>
</head>
<style>
body {
	display: flex;
	justify-content: center;
	align-items: center;
	height: 100vh;
}

.container {
	padding: 20px 25px;
	border: 1px solid black;
	border-radius: 5px;
	width: 350px;
}

.container h2 {
	margin-bottom: 5px;
	font-size: 22px;
}

.container p {
	margin-bottom: 15px;
	font-size: 14px;
}

label {
	display: block;
	margin-top: 10px;
	font-size: 14px;
}

label span {
	color: red;<html>
<body>
	<h2>Welcome to Contact us Management</h2>
</body>
</html>
	
}

input, textarea {
	width: 100%;
	padding: 8px;
	margin-top: 5px;
	border: 1px solid grey;
	border-radius: 3px;
	font-size: 14px;
}

textarea {
	resize: vertical;
	min-height: 80px;
}

button {
	width: 100%;
	padding: 10px;
	margin-top: 15px;
	border: none;
	background-color: grey;
	font-size: 16px;
	border-radius: 3px;
}

</style>
<body>
	<div class="container">
		<div class="container-top">
			<h2>Contact Us</h2>
			<p>Please fill this form in a decent manner</p>
		</div>
		<form action="contactus" method="post">
			<label for="fullname">Full Name <span>*</span></label><br />
			<input type="text" id="fullname" name="fullname" required/><br /> 
			<label for="email">E-mail <span>*</span></label><br /> 
			<input type="email" id="email" name="email" required/><br />
			<p>example@example.com</p>
			<br /> <label for="message">Message <span>*</span></label><br />
			<textarea id="message" name="message" required></textarea>
			<br />
			<button>SUBMIT</button>
		</form>
	</div>
</body>
</html>