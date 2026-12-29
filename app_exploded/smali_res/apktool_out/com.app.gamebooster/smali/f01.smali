.class public final Lf01;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final synthetic a:Lf01;

.field public static final b:Lv42;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lf01;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lf01;->a:Lf01;

    sget-object v0, LLH;->E:LLH;

    invoke-static {v0}, Ls81;->U(Lte0;)Lv42;

    move-result-object v0

    sput-object v0, Lf01;->b:Lv42;

    return-void
.end method

.method public static a()Ljava/util/List;
    .locals 1

    sget-object v0, Lf01;->b:Lv42;

    invoke-virtual {v0}, Lv42;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/List;

    return-object v0
.end method
