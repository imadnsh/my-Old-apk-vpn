.class public final synthetic Lxy1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/facebook/react/bridge/Callback;


# instance fields
.field public final synthetic a:Lzy1;

.field public final synthetic b:I

.field public final synthetic c:[Ljava/lang/String;

.field public final synthetic d:[I


# direct methods
.method public synthetic constructor <init>(Lzy1;I[Ljava/lang/String;[I)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lxy1;->a:Lzy1;

    iput p2, p0, Lxy1;->b:I

    iput-object p3, p0, Lxy1;->c:[Ljava/lang/String;

    iput-object p4, p0, Lxy1;->d:[I

    return-void
.end method


# virtual methods
.method public final invoke([Ljava/lang/Object;)V
    .locals 4

    iget-object p1, p0, Lxy1;->a:Lzy1;

    iget-object v0, p1, Lzy1;->c:Ldn1;

    if-eqz v0, :cond_0

    iget v1, p0, Lxy1;->b:I

    iget-object v2, p0, Lxy1;->c:[Ljava/lang/String;

    iget-object v3, p0, Lxy1;->d:[I

    invoke-interface {v0, v1, v2, v3}, Ldn1;->onRequestPermissionsResult(I[Ljava/lang/String;[I)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x0

    iput-object v0, p1, Lzy1;->c:Ldn1;

    :cond_0
    return-void
.end method
