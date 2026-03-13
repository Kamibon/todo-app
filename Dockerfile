
FROM node:22

WORKDIR /app

COPY frontend/task-app/package*.json ./

RUN npm install

COPY . .

EXPOSE 4200

CMD ["npm", "start"]