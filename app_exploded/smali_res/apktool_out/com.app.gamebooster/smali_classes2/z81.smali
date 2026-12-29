.class public final Lz81;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public a:J

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Lcom/facebook/react/bridge/ReactApplicationContext;

.field public final synthetic d:I


# direct methods
.method public constructor <init>(Ljava/lang/String;Lcom/facebook/react/bridge/ReactApplicationContext;I)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lz81;->b:Ljava/lang/String;

    iput-object p2, p0, Lz81;->c:Lcom/facebook/react/bridge/ReactApplicationContext;

    iput p3, p0, Lz81;->d:I

    invoke-static {}, Ljava/lang/System;->nanoTime()J

    move-result-wide p1

    iput-wide p1, p0, Lz81;->a:J

    return-void
.end method
