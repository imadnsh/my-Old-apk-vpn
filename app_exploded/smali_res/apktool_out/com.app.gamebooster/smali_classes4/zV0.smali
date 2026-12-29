.class public final LzV0;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final synthetic a:LzV0;

.field public static final b:LBx0;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    new-instance v0, LzV0;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, LzV0;->a:LzV0;

    new-instance v0, LBx0;

    const v1, 0xffff

    const/4 v2, 0x1

    const/4 v3, 0x0

    invoke-direct {v0, v3, v1, v2}, Lzx0;-><init>(III)V

    sput-object v0, LzV0;->b:LBx0;

    return-void
.end method
