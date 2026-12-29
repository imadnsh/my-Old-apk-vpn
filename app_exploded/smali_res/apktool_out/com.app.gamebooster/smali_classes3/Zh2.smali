.class public final LZh2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lai2;


# instance fields
.field public final a:LBh2;

.field public final synthetic b:Lei2;


# direct methods
.method public constructor <init>(Lei2;LBh2;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LZh2;->b:Lei2;

    iput-object p2, p0, LZh2;->a:LBh2;

    return-void
.end method


# virtual methods
.method public final execute()V
    .locals 2

    iget-object v0, p0, LZh2;->b:Lei2;

    iget-object v0, v0, Lei2;->b:LN61;

    iget-object v1, p0, LZh2;->a:LBh2;

    invoke-interface {v1, v0}, LBh2;->d(LN61;)V

    return-void
.end method
