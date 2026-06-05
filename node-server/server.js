const express = require('express');
const os = require('os');
const app = express();
const port = 3000;
app.get('/', (req, res) => {
  res.send(`<h1>Running on ${os.hostname()}</h1>`);
});
app.listen(port, () => {
  console.log(`Example app listening at http://localhost:${port}`);
});