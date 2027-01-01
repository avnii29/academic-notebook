
const http = require('http');
const os = require('os');
const path = require('path');
const EventEmitter = require('events');

const event = new EventEmitter();

event.on('welcome', () => {
    console.log('Welcome event occurred!');
});

const server = http.createServer((req, res) => {
    res.writeHead(200, { 'Content-Type': 'text/html' });

    res.write('<h1>My Custom Node.js Server</h1>');
    res.write('<p>Operating System: ' + os.platform() + '</p>');
    res.write('<p>File Name: ' + path.basename(__filename) + '</p>');
    res.write('<p>Directory: ' + path.dirname(__filename) + '</p>');

    res.end('<p>Server is working!</p>');

    event.emit('welcome');
});

server.listen(3000, () => {
    console.log('Server running at http://localhost:3000');
});