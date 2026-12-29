.class public interface abstract Lcom/ironsource/u4;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ironsource/u4$a;,
        Lcom/ironsource/u4$b;,
        Lcom/ironsource/u4$c;,
        Lcom/ironsource/u4$d;
    }
.end annotation


# static fields
.field public static final a:Lcom/ironsource/u4$c;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    sget-object v0, Lcom/ironsource/u4$c;->a:Lcom/ironsource/u4$c;

    sput-object v0, Lcom/ironsource/u4;->a:Lcom/ironsource/u4$c;

    return-void
.end method

.method public static a(Lcom/ironsource/m7;)Lcom/ironsource/u4;
    .locals 1

    .line 1
    sget-object v0, Lcom/ironsource/u4;->a:Lcom/ironsource/u4$c;

    invoke-virtual {v0, p0}, Lcom/ironsource/u4$c;->a(Lcom/ironsource/m7;)Lcom/ironsource/u4;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public abstract a()V
.end method

.method public abstract a(Lcom/ironsource/u4$d;)V
.end method
