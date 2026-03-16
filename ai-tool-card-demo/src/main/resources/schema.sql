-- Create database
CREATE DATABASE IF NOT EXISTS ai_tool_card_db DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;

USE ai_tool_card_db;

-- AI Category Card table
DROP TABLE IF EXISTS ai_category_card;
CREATE TABLE ai_category_card (
    category_id INT PRIMARY KEY AUTO_INCREMENT,
    category_name_cn VARCHAR(100) NOT NULL,
    category_name_zh VARCHAR(100) NOT NULL,
    create_date DATETIME DEFAULT CURRENT_TIMESTAMP,
    modify_date DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='AI Category Card';

-- AI Label table
DROP TABLE IF EXISTS ai_label;
CREATE TABLE ai_label (
    label_id INT PRIMARY KEY AUTO_INCREMENT,
    label_zh VARCHAR(100) NOT NULL,
    label_en VARCHAR(100) NOT NULL,
    create_date DATETIME DEFAULT CURRENT_TIMESTAMP,
    modify_date DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='AI Label';

-- AI Tool Card table
DROP TABLE IF EXISTS ai_tool_card;
CREATE TABLE ai_tool_card (
    card_id INT PRIMARY KEY AUTO_INCREMENT,
    card_name_cn VARCHAR(200) NOT NULL,
    card_name_zh VARCHAR(200) NOT NULL,
    card_description_cn TEXT,
    card_description_zh TEXT,
    link TEXT,
    category_id INT NOT NULL,
    image_link VARCHAR(500),
    create_date DATETIME DEFAULT CURRENT_TIMESTAMP,
    modify_date DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    CONSTRAINT fk_tool_category FOREIGN KEY (category_id) REFERENCES ai_category_card(category_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='AI Tool Card';

-- AI Tool Card Label relation table (many-to-many)
DROP TABLE IF EXISTS ai_tool_card_label;
CREATE TABLE ai_tool_card_label (
    id INT PRIMARY KEY AUTO_INCREMENT,
    card_id INT NOT NULL,
    label_id INT NOT NULL,
    create_date DATETIME DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_rel_card FOREIGN KEY (card_id) REFERENCES ai_tool_card(card_id) ON DELETE CASCADE,
    CONSTRAINT fk_rel_label FOREIGN KEY (label_id) REFERENCES ai_label(label_id),
    UNIQUE KEY uk_card_label (card_id, label_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='AI Tool Card Label Relation';

-- Insert sample data
INSERT INTO ai_category_card (category_name_cn, category_name_zh) VALUES 
('Text Generation', '文本生成'),
('Image Generation', '图像生成'),
('Code Assistant', '代码助手');

INSERT INTO ai_label (label_zh, label_en) VALUES 
('免费', 'Free'),
('付费', 'Paid'),
('开源', 'Open Source'),
('AI驱动', 'AI Powered');

INSERT INTO ai_tool_card (card_name_cn, card_name_zh, card_description_cn, card_description_zh, link, category_id, image_link) VALUES 
('ChatGPT', 'ChatGPT', 'Powerful text generation AI assistant', '强大的文本生成AI助手', 'https://chat.openai.com', 1, 'https://example.com/chatgpt.png'),
('Midjourney', 'Midjourney', 'AI image generation tool', 'AI图像生成工具', 'https://midjourney.com', 2, 'https://example.com/midjourney.png'),
('GitHub Copilot', 'GitHub Copilot', 'AI code completion assistant', 'AI代码补全助手', 'https://github.com/features/copilot', 3, 'https://example.com/copilot.png');

INSERT INTO ai_tool_card_label (card_id, label_id) VALUES 
(1, 2),
(1, 4),
(2, 2),
(2, 4),
(3, 2),
(3, 3),
(3, 4);