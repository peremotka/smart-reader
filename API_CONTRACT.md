## API Contract: Java <-> Python

Взаимодействие между бэкендом (Java/Spring Boot) и NLP-сервисом (Python/FastAPI).

### 1. Запрос: Java -> Python (Анализ текста)
* **Endpoint:** `POST /analyze`
* **Описание:** Отправка сырого текста для проведения NLP-анализа.

**Request Body (JSON):**
```json
{
  "text": "Your raw text here...",
  "user_level": "B1" 
}
```

### 2. Ответ: Python -> Java (Результаты анализа)
* **Статус:** 200 OK
* **Описание:** Возвращает аналитические данные и список слов для изучения.

Python-пайплайн возвращает структуру данных в следующем формате (массив words_to_learn гарантированно отсортирован по убыванию частоты count):

```json
{
  "analytics": {
    "total_characters": 1245,
    "total_words_count": 184,
    "complex_words_count": 3
  },
  "words_to_learn": [
    {
      "word": "pipeline",
      "count": 5,
      "level": "B1"
    },
    {
      "word": "obsolete",
      "count": 2,
      "level": "C1"
    },
    {
      "word": "mitigate",
      "count": 1,
      "level": "B2"
    }
  ]
}
```

### Спецификация типов (Data Types)

#### Request
| Поле | Тип | Описание |
| :--- | :--- | :--- |
| `text` | String | Текст для анализа. |
| `user_level` | String | Уровень владения языком (например, 'A1', 'B1', 'C1'). |

#### Response
| Поле | Тип | Описание |
| :--- | :--- | :--- |
| `analytics` | Object | Статистика текста. |
| `analytics.total_characters` | Integer | Общее количество символов. |
| `analytics.total_words_count` | Integer | Общее количество слов. |
| `analytics.complex_words_count` | Integer | Количество слов, требующих внимания. |
| `words_to_learn` | Array of Objects | Список слов для изучения. |
| `words_to_learn[].word` | String | Само слово. |
| `words_to_learn[].count` | Integer | Частота появления в тексте. |
| `words_to_learn[].level` | String | Уровень сложности слова. |