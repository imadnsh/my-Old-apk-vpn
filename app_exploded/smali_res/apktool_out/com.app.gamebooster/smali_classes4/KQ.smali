.class public abstract LKQ;
.super Ljm;
.source "SourceFile"


# instance fields
.field public final b:Ljm;


# direct methods
.method public constructor <init>(Ljm;)V
    .locals 1

    const-string v0, "consumer"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljm;-><init>()V

    iput-object p1, p0, LKQ;->b:Ljm;

    return-void
.end method


# virtual methods
.method public d()V
    .locals 1

    iget-object v0, p0, LKQ;->b:Ljm;

    invoke-virtual {v0}, Ljm;->c()V

    return-void
.end method

.method public f(Ljava/lang/Throwable;)V
    .locals 1

    const-string v0, "t"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LKQ;->b:Ljm;

    invoke-virtual {v0, p1}, Ljm;->e(Ljava/lang/Throwable;)V

    return-void
.end method

.method public j(F)V
    .locals 1

    iget-object v0, p0, LKQ;->b:Ljm;

    invoke-virtual {v0, p1}, Ljm;->i(F)V

    return-void
.end method
