.class public final Lid1;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Lid1;

.field public static final b:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lid1;

    invoke-direct {v0}, Lid1;-><init>()V

    sput-object v0, Lid1;->a:Lid1;

    const/4 v0, 0x1

    sput-boolean v0, Lid1;->b:Z

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method
