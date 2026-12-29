.class public abstract LUC0;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Lo41;

.field public static final b:Lo41;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "getFirst"

    invoke-static {v0}, Lo41;->e(Ljava/lang/String;)Lo41;

    move-result-object v0

    sput-object v0, LUC0;->a:Lo41;

    const-string v0, "getLast"

    invoke-static {v0}, Lo41;->e(Ljava/lang/String;)Lo41;

    move-result-object v0

    sput-object v0, LUC0;->b:Lo41;

    return-void
.end method
