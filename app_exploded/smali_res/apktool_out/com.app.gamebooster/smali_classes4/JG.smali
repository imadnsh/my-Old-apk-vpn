.class public final LJG;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LGG;


# instance fields
.field public final a:Lkotlin/jvm/functions/Function1;

.field public final b:LGG;


# direct methods
.method public constructor <init>(LGG;Lkotlin/jvm/functions/Function1;)V
    .locals 1

    const-string v0, "baseKey"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, LJG;->a:Lkotlin/jvm/functions/Function1;

    instance-of p2, p1, LJG;

    if-eqz p2, :cond_0

    check-cast p1, LJG;

    iget-object p1, p1, LJG;->b:LGG;

    :cond_0
    iput-object p1, p0, LJG;->b:LGG;

    return-void
.end method
