# Write your MySQL query statement below
select distinct author_id as id from views
where author_id=Viewer_id
order by viewer_id asc;