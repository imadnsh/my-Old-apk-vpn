.class public final LKV0;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:LjU;

.field public final b:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LAu2;LAu2;Ljava/lang/Object;)V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, LjU;

    const/16 v1, 0x12

    invoke-direct {v0, p1, p2, p3, v1}, LjU;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    iput-object v0, p0, LKV0;->a:LjU;

    iput-object p3, p0, LKV0;->b:Ljava/lang/Object;

    return-void
.end method

.method public static a(LjU;Ljava/lang/Object;Ljava/lang/Object;)I
    .locals 2

    iget-object v0, p0, LjU;->b:Ljava/lang/Object;

    check-cast v0, LAu2;

    const/4 v1, 0x1

    invoke-static {v0, v1, p1}, LJ60;->a(LAu2;ILjava/lang/Object;)I

    move-result p1

    iget-object p0, p0, LjU;->c:Ljava/lang/Object;

    check-cast p0, LAu2;

    const/4 v0, 0x2

    invoke-static {p0, v0, p2}, LJ60;->a(LAu2;ILjava/lang/Object;)I

    move-result p0

    add-int/2addr p0, p1

    return p0
.end method
