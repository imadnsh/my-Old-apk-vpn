.class public final LA8;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LYP1;


# instance fields
.field public a:Z

.field public final synthetic b:LAS1;


# direct methods
.method public constructor <init>(LAS1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LA8;->b:LAS1;

    return-void
.end method


# virtual methods
.method public final a(LXP1;Ljava/lang/Object;)V
    .locals 0

    iget-object p1, p0, LA8;->b:LAS1;

    if-ne p2, p1, :cond_0

    const/4 p1, 0x1

    iput-boolean p1, p0, LA8;->a:Z

    :cond_0
    return-void
.end method
