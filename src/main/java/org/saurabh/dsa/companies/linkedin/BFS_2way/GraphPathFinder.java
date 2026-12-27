package org.saurabh.dsa.companies.linkedin.BFS_2way;


import java.util.*;

public class GraphPathFinder {
    public List<Integer> findPath(Map<Integer, List<Integer>> graph, int source, int target){
        if(! graph.containsKey(source) || ! graph.containsKey(target)){ return null;}
        if(source == target)  {return List.of(source);}

        Queue<Integer> sourceQueue = new LinkedList<>();
        Map<Integer, Integer> sourceParent = new HashMap<>();
        sourceQueue.add(source);
        sourceParent.put(source, null);

        Queue<Integer> targetQueue = new LinkedList<>();
        Map<Integer, Integer> targetParent = new HashMap<>();
        targetQueue.add(target);
        targetParent.put(target, null);

        while( ! sourceQueue.isEmpty() &&  ! targetQueue.isEmpty()){
            int[] intersectionEdge = null;
            if(sourceQueue.size() <= targetQueue.size()){
                intersectionEdge = findPath(graph, sourceQueue, sourceParent, targetParent, true);
            } else{
                intersectionEdge = findPath(graph, targetQueue, targetParent, sourceParent, false);
            }
            if(intersectionEdge != null) {
                return resolvePath(sourceParent, targetParent, intersectionEdge[0], intersectionEdge[1]);
            }
        }

        return null;
    }

    private int[] findPath(Map<Integer, List<Integer>> graph, Queue<Integer> queue, Map<Integer, Integer> selfParent, Map<Integer, Integer> otherParent, boolean isSourceSide) {
        int queueSize = queue.size();

        for(int i = 0; i < queueSize; i++) {
            int current = queue.poll();
            for(int neighbour : graph.getOrDefault(current, new ArrayList<>())){
                if(otherParent.containsKey(neighbour)){
                    if(isSourceSide){
                        return new int[]{current, neighbour};
                    } else {
                        return new int[]{neighbour, current};
                    }
                }

                if(!selfParent.containsKey(neighbour)){
                    queue.offer(neighbour);
                    selfParent.put(neighbour, current);
                }
            }
        }
        return null;
    }

    private List<Integer> resolvePath(Map<Integer, Integer> sourceParent, Map<Integer, Integer> targetParent, int edgeStart, int edgeEnd) {
        List<Integer> path = new ArrayList<>();
        Integer current = edgeStart;
        while(current != null){
            path.add(current);
            current = sourceParent.get(current);
        }

        path = path.reversed();

        current = edgeEnd;
        while(current != null){
            path.add(current);
            current = targetParent.get(current);
        }

        return path;
    }

}


