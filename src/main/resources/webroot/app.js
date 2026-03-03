// Test functions for each REST service
function testHello() {
    const name = document.getElementById('nameInput').value || 'World';
    fetch(`/App/hello?name=${encodeURIComponent(name)}`)
        .then(response => response.text())
        .then(data => {
            document.getElementById('helloResult').textContent = data;
        })
        .catch(error => {
            document.getElementById('helloResult').textContent = 'Error: ' + error;
        });
}

function testPi() {
    fetch('/App/pi')
        .then(response => response.text())
        .then(data => {
            document.getElementById('piResult').textContent = 'π = ' + data;
        })
        .catch(error => {
            document.getElementById('piResult').textContent = 'Error: ' + error;
        });
}

function testSin() {
    const degrees = document.getElementById('sinInput').value || '0';
    fetch(`/App/sin?degrees=${encodeURIComponent(degrees)}`)
        .then(response => response.text())
        .then(data => {
            document.getElementById('sinResult').textContent = `sin(${degrees}°) = ${data}`;
        })
        .catch(error => {
            document.getElementById('sinResult').textContent = 'Error: ' + error;
        });
}

function testCos() {
    const degrees = document.getElementById('cosInput').value || '0';
    fetch(`/App/cos?degrees=${encodeURIComponent(degrees)}`)
        .then(response => response.text())
        .then(data => {
            document.getElementById('cosResult').textContent = `cos(${degrees}°) = ${data}`;
        })
        .catch(error => {
            document.getElementById('cosResult').textContent = 'Error: ' + error;
        });
}

// Add enter key support for inputs
document.addEventListener('DOMContentLoaded', function() {
    document.getElementById('nameInput').addEventListener('keypress', function(e) {
        if (e.key === 'Enter') testHello();
    });
    
    document.getElementById('sinInput').addEventListener('keypress', function(e) {
        if (e.key === 'Enter') testSin();
    });
    
    document.getElementById('cosInput').addEventListener('keypress', function(e) {
        if (e.key === 'Enter') testCos();
    });
});
