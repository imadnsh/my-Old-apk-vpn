.class public abstract LUf0;
.super LD1;
.source "SourceFile"

# interfaces
.implements Ljava/io/Serializable;


# direct methods
.method public static e(LD1;LD1;ILBu2;Ljava/lang/Class;)LRf0;
    .locals 6

    sget-object v2, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    new-instance v0, LRf0;

    new-instance v4, LPf0;

    const/4 v1, 0x1

    invoke-direct {v4, p2, p3, v1}, LPf0;-><init>(ILBu2;Z)V

    move-object v1, p0

    move-object v3, p1

    move-object v5, p4

    invoke-direct/range {v0 .. v5}, LRf0;-><init>(LD1;Ljava/lang/Object;LD1;LPf0;Ljava/lang/Class;)V

    return-object v0
.end method

.method public static f(LD1;Ljava/lang/Object;LD1;ILBu2;Ljava/lang/Class;)LRf0;
    .locals 3

    move v0, p3

    move-object p3, p2

    move-object p2, p1

    move-object p1, p0

    new-instance p0, LRf0;

    move-object v1, p4

    new-instance p4, LPf0;

    const/4 v2, 0x0

    invoke-direct {p4, v0, v1, v2}, LPf0;-><init>(ILBu2;Z)V

    invoke-direct/range {p0 .. p5}, LRf0;-><init>(LD1;Ljava/lang/Object;LD1;LPf0;Ljava/lang/Class;)V

    return-object p0
.end method
