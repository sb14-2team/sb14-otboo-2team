# 생성 결과

output "current_user_arn" {
  description = "현재 AWS 인증 주체의 ARN"
  value       = data.aws_caller_identity.current.arn
}

output "vpc_id" {
  description = "ID of the VPC"
  value       = aws_vpc.main.id
}

output "public_subnet_ids" {
  description = "Public subnet IDs by availability zone"

  value = {
    for az, subnet in aws_subnet.public :
    az => subnet.id
  }
}

output "private_app_subnet_ids" {
  description = "Private application subnet IDs by availability zone"

  value = {
    for az, subnet in aws_subnet.private_app :
    az => subnet.id
  }
}

output "private_db_subnet_ids" {
  description = "Private database subnet IDs by availability zone"

  value = {
    for az, subnet in aws_subnet.private_db :
    az => subnet.id
  }
}

output "security_group_ids" {
  description = "Security group IDs by service"

  value = {
    for name, sg in aws_security_group.this :
    name => sg.id
  }
}

output "nat_gateway_id" {
  description = "NAT Gateway ID when enabled"
  value       = one(aws_nat_gateway.main[*].id)
}

output "nat_public_ip" {
  description = "Public IP address of the NAT Gateway"
  value       = one(aws_eip.nat[*].public_ip)
}

output "nginx_instance_id" {
  description = "Nginx EC2 instance ID"
  value       = aws_instance.nginx.id
}

output "nginx_public_ip" {
  description = "Nginx EC2 public IP address"
  value       = aws_instance.nginx.public_ip
}

output "nginx_private_ip" {
  description = "Nginx EC2 private IP address"
  value       = aws_instance.nginx.private_ip
}
