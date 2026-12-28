# Terraform state 저장을 위한 s3

provider "aws" {
  region = "ap-northeast-2"

  default_tags {
    tags = {
      Project     = "otboo"
      Environment = "bootstrap"
      ManagedBy   = "Terraform"
    }
  }
}
