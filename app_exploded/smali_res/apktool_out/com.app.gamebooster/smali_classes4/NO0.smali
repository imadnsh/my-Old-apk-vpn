.class public final LNO0;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:LSx0;

.field public final b:LLl1;


# direct methods
.method public constructor <init>(Ls31;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LNO0;->a:LSx0;

    new-instance p1, LLl1;

    const/4 v0, 0x0

    invoke-direct {p1, v0}, LLl1;-><init>(I)V

    iput-object p1, p0, LNO0;->b:LLl1;

    return-void
.end method
