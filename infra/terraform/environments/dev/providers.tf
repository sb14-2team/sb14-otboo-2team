# Aws 연동 설정
provider "aws" {
  region = "ap-northeast-2"

  default_tags {
    tags = {
      Project     = "otboo"
      Environment = "dev"
      ManagedBy   = "Terraform"
    }
  }
}
