.class public final LRB0;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:LmZ;

.field public b:Z


# direct methods
.method public constructor <init>(LAQ1;)V
    .locals 9

    const-string v0, "descriptor"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, LmZ;

    new-instance v1, LGg;

    const/4 v7, 0x0

    const/4 v8, 0x3

    const/4 v2, 0x2

    const-class v4, LRB0;

    const-string v5, "readIfAbsent"

    const-string v6, "readIfAbsent(Lkotlinx/serialization/descriptors/SerialDescriptor;I)Z"

    move-object v3, p0

    invoke-direct/range {v1 .. v8}, LGg;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;II)V

    invoke-direct {v0, p1, v1}, LmZ;-><init>(LAQ1;LGg;)V

    iput-object v0, v3, LRB0;->a:LmZ;

    return-void
.end method
