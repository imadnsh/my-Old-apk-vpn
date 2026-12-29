.class public final LLt;
.super LQt;
.source "SourceFile"

# interfaces
.implements LUp;


# instance fields
.field public final f:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Ljava/lang/Object;Ljava/lang/reflect/Method;)V
    .locals 2

    const-string v0, "method"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    const/4 v1, 0x4

    invoke-direct {p0, p2, v0, v1}, LQt;-><init>(Ljava/lang/reflect/Method;ZI)V

    iput-object p1, p0, LLt;->f:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final call([Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    const-string v0, "args"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0, p1}, LRt;->d([Ljava/lang/Object;)V

    iget-object v0, p0, LLt;->f:Ljava/lang/Object;

    invoke-virtual {p0, v0, p1}, LQt;->f(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
