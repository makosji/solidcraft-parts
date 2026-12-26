{
  "commands": [
    {
      "command": "solid.box",
      "params": {
        "length": 32,
        "width": 32,
        "height": 24,
        "body_name": "Head"
      }
    },
    {
      "command": "solid.cylinder",
      "params": {
        "diameter": 4.8,
        "height": 1.8,
        "base": [8, 8, 24],
        "operation": "join"
      }
    },
    {
      "command": "solid.cylinder",
      "params": {
        "diameter": 4.8,
        "height": 1.8,
        "base": [24, 8, 24],
        "operation": "join"
      }
    },
    {
      "command": "solid.cylinder",
      "params": {
        "diameter": 4.8,
        "height": 1.8,
        "base": [8, 24, 24],
        "operation": "join"
      }
    },
    {
      "command": "solid.cylinder",
      "params": {
        "diameter": 4.8,
        "height": 1.8,
        "base": [24, 24, 24],
        "operation": "join"
      }
    },
    {
      "command": "appearance.assign",
      "params": {
        "bodies": ["Head"],
        "color": "#E23636"
      }
    }
  ]
}
