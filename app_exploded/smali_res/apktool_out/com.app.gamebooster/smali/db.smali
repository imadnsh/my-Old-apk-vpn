.class public final synthetic Ldb;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic a:LRq;

.field public final synthetic b:J


# direct methods
.method public synthetic constructor <init>(LRq;J)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ldb;->a:LRq;

    iput-wide p2, p0, Ldb;->b:J

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 3

    iget-wide v0, p0, Ldb;->b:J

    iget-object v2, p0, Ldb;->a:LRq;

    check-cast v2, LqS1;

    invoke-virtual {v2, v0, v1}, LqS1;->createShader-uvyYCjk(J)Landroid/graphics/Shader;

    move-result-object v0

    return-object v0
.end method
