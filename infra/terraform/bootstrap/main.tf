# Terraform State저장을 위한 디렉터리

#s3 버킷 생성
resource "aws_s3_bucket" "tfstate" {
  bucket_prefix = "otboo-tfstate-"

  lifecycle {
    prevent_destroy = true
  }
}

# S3 버전관리 설정
resource "aws_s3_bucket_versioning" "tfstate" {
  bucket = aws_s3_bucket.tfstate.id

  versioning_configuration {
    status = "Enabled"
  }
}

# 퍼블릭 접근 차단 설정
resource "aws_s3_bucket_public_access_block" "tfstate" {
  bucket = aws_s3_bucket.tfstate.id

  block_public_acls       = true
  block_public_policy     = true
  ignore_public_acls      = true
  restrict_public_buckets = true
}

# 서버 측 암호화 설정
resource "aws_s3_bucket_server_side_encryption_configuration" "tfstate" {
  bucket = aws_s3_bucket.tfstate.id

  rule {
    apply_server_side_encryption_by_default {
      sse_algorithm = "AES256"
    }
  }
}


