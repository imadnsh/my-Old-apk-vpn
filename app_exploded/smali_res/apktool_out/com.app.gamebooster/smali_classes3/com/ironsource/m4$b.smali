.class public Lcom/ironsource/m4$b;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ironsource/m4;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "b"
.end annotation


# static fields
.field public static final b:I = 0x3e8

.field public static final c:I = 0x30d40


# instance fields
.field final synthetic a:Lcom/ironsource/m4;


# direct methods
.method public constructor <init>(Lcom/ironsource/m4;)V
    .locals 0

    iput-object p1, p0, Lcom/ironsource/m4$b;->a:Lcom/ironsource/m4;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method
