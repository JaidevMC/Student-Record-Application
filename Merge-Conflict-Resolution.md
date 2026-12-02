# Merge Conflict Resolution

## Objective

To demonstrate how merge conflicts occur in Git and how they can be resolved manually.

## Branches Created

- main
- feature/passed-students
- conflict-a
- conflict-b

## Cause of the Conflict

Both conflict-a and conflict-b were created from the main branch. The same Application Status line in README.md was modified differently.

- Original content: Basic Version
- conflict-a: Advanced Version
- conflict-b: Professional Version

After merging conflict-a into main, merging conflict-b caused a content conflict because both branches modified the same line.

## Resolution Process

1. Identified the conflicting README.md file using Git status.
2. Opened README.md in Visual Studio Code.
3. Examined the current and incoming changes.
4. Removed the Git conflict markers.
5. Combined both changes into Advanced Professional Version.
6. Saved and staged the resolved file.
7. Committed the merge conflict resolution.

## Commands Used

`git merge conflict-b`

`git status`

`git add README.md`

`git commit -m "Resolved merge conflict in README"`

## Final Result

The merge conflict was successfully resolved, and both branches were merged into the main branch.

## Conclusion

Merge conflicts occur when Git cannot automatically combine competing changes. Manual conflict resolution allows developers to review changes and maintain the correct final version of a file.