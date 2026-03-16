-- Create database
CREATE DATABASE IF NOT EXISTS ai_tool_card_db DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;

USE ai_tool_card_db;

-- AI Category Card table
DROP TABLE IF EXISTS ai_category_card;
CREATE TABLE ai_category_card (
    category_id INT PRIMARY KEY AUTO_INCREMENT,
    category_name_cn VARCHAR(100) NOT NULL,
    category_name_zh VARCHAR(100) NOT NULL,
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='AI Category Card';

-- AI Tool Card table
DROP TABLE IF EXISTS ai_tool_card;
CREATE TABLE ai_tool_card (
    card_id INT PRIMARY KEY AUTO_INCREMENT,
    card_name_cn VARCHAR(200) NOT NULL,
    card_name_zh VARCHAR(200) NOT NULL,
    card_description_cn TEXT,
    card_description_zh TEXT,
    category_id INT NOT NULL,
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    CONSTRAINT fk_category FOREIGN KEY (category_id) REFERENCES ai_category_card(category_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='AI Tool Card';

-- Insert sample data
INSERT INTO ai_category_card (category_name_cn, category_name_zh) VALUES 
('Text Generation', '文本生成'),
('Image Generation', '图像生成'),
('Code Assistant', '代码助手');

INSERT INTO ai_tool_card (card_name_cn, card_name_zh, card_description_cn, card_description_zh, category_id) VALUES 
('ChatGPT', 'ChatGPT', 'Powerful text generation AI assistant', '强大的文本生成AI助手', 1),
('Midjourney', 'Midjourney', 'AI image generation tool', 'AI图像生成工具', 2),
('GitHub Copilot', 'GitHub Copilot', 'AI code completion assistant', 'AI代码补全助手', 3);