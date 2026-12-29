.class public final LA5;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LA5;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, LA5;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, LA5;->a:LA5;

    return-void
.end method


# virtual methods
.method public final a()I
    .locals 1

    invoke-static {}, LS2;->y()I

    move-result v0

    return v0
.end method
