

output "state_bucket_name" {
  description = "Terraform State 저장용 s3 버킷 이름"
  value       = aws_s3_bucket.tfstate.id
}

output "state_bucket_arn" {
  description = "Terraform State 저장용 s3 버킷 arn"
  value       = aws_s3_bucket.tfstate.arn
}
