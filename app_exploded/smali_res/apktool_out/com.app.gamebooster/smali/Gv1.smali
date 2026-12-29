.class public final LGv1;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:LK22;


# direct methods
.method public constructor <init>(Ljava/lang/String;LK22;)V
    .locals 1

    const-string v0, "status"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LGv1;->a:Ljava/lang/String;

    iput-object p2, p0, LGv1;->b:LK22;

    return-void
.end method
